import json
import os
from pathlib import Path
from typing import List, Dict, Any


def export_to_json(
    results: List[Dict[str, Any]],
    origin: str,
    destination: str,
    date: str,
    output_dir: str = "../java/data",
) -> str:
    """
    Export transportation results to a JSON file with standardized naming.

    Args:
        results: List of dictionaries containing transportation data
        origin: Origin location (e.g., 'new-york-ny')
        destination: Destination location (e.g., 'boston-ma')
        date: Date in YYYY-MM-DD format
        output_dir: Directory to save the JSON file (default: 'data')

    Returns:
        str: Full path to the created JSON file
    """
    Path(output_dir).mkdir(parents=True, exist_ok=True)

    filename = f"transportation_{origin}_{destination}_{date}.json"
    filepath = os.path.join(output_dir, filename)

    formatted_results = []
    for result in results:
        formatted_results.append(
            {
                "provider": result.get("provider", ""),
                "price": result.get("price", ""),
                "departTime": result.get("depart_time", ""),
                "departLocation": result.get("depart_location", ""),
                "arriveTime": result.get("arrive_time", ""),
                "arriveLocation": result.get("arrive_location", ""),
                "duration": result.get("duration", ""),
                "transfers": result.get("transfers", ""),
            }
        )

    with open(filepath, "w", encoding="utf-8") as f:
        json.dump(formatted_results, f, indent=2, ensure_ascii=False)

    print(f"Successfully saved {len(formatted_results)} results to: {filepath}")
    return filepath
